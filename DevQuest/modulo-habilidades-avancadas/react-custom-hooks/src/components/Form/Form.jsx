import { useFormInput } from "../../hooks/useFormInput";

export default function Form() {
    const firstNameProps = useFormInput("Erick");
    const lastNameProps = useFormInput("Fonseca");

    return (
        <>
            <label>
                First name:
                <input {...firstNameProps} />
            </label>

            <label>
                Last name:
                <input {...lastNameProps} />
            </label>

            <p><b>Good afternon {firstNameProps.value} {lastNameProps.value}!👋</b></p>
        </>
    );
}